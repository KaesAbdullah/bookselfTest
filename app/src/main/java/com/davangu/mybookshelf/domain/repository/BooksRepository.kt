package com.davangu.mybookshelf.domain.repository

import com.davangu.mybookshelf.domain.model.Book

interface BooksRepository {
    fun getAllBooks():List<Book>
}