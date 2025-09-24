package com.android.roomdb_testing

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class QuotesDaoTest {
    lateinit var quoteDatabase: QuoteDatabase
    lateinit var quotesDao: QuotesDao

    @Before
    fun setUp() {
        /*In Memory database object*/
        quoteDatabase = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            QuoteDatabase::class.java
        ).allowMainThreadQueries().build()
        quotesDao = quoteDatabase.quoteDao()
    }

    @Test
    fun insertQuote_expectedSingleQuote() = runBlocking {
        val quote = Quote(0, "Please insert a quote", "Test")
        quotesDao.insertQuote(quote)
        //After Insert we will check if any object in Room or not.
        val result = quotesDao.getQuotes().first()//first() is a suspend function. Whenever value inserted it will emit same value
        assertEquals(1, result.size)
        assertEquals("Please insert a quote", result[0].text)
    }

    @Test
    fun deleteQuote_expectedNoResults() = runBlocking {
        val quote = Quote(0, "Please insert a quote", "Test")
        quotesDao.insertQuote(quote)
        quotesDao.delete()
        val result = quotesDao.getQuotes().first()
        assertEquals(0, result.size)
    }

    @Test
    fun updateQuote_expectedUpdatedText() = runBlocking {
        val quote = Quote(0, "Please insert a quote", "Test")
        quotesDao.insertQuote(quote)
        quote.text = "This is updated quote"
        quotesDao.updateQuote(quote)
        val result = quotesDao.getQuotes().first()
        assertEquals("This is updated quote", result[0].text)
    }

    @Test
    fun insertQuote_expectedInsertedId() = runBlocking {
        val quote = Quote(0, "Please insert a quote", "Test")
        val result = quotesDao.insertQuote(quote)
        assertEquals(1, result)
    }

    @After
    fun tearDown() {
        quoteDatabase.close()
    }
}