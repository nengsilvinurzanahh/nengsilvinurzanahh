package com.example.nsilvii

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class UserDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "userDB"
        private const val DATABASE_VERSION = 1

        private const val TABLE_USER = "users"
        private const val COLUMN_ID = "id"
        private const val COLUMN_USERNAME = "username"
        private const val COLUMN_PASSWORD = "password"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val create = """
            CREATE TABLE $TABLE_USER (
              $COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT,
              $COLUMN_USERNAME TEXT,
              $COLUMN_PASSWORD TEXT
            )
        """.trimIndent()
//        val createTable = ("CREATE TABLE $TABLE_USER (" +
//                "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, "+
//                "$COLUMN_USERNAME TEXT, " +
//                "$COLUMN_PASSWORD TEXT)")
        db.execSQL(create)

        val insertData =  """
            INSERT INTO $TABLE_USER ($COLUMN_USERNAME, $COLUMN_PASSWORD) VALUES ('admin', '123456')
        """.trimIndent()

        db.execSQL(insertData)

        //Tambahkan user contoh default
//        val defaultUser = ContentValues().apply {
//            put(COLUMN_USERNAME, "admin")
//            put(COLUMN_PASSWORD, "1234")
//        }
//        db.insert(TABLE_USER, null, defaultUser)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USER")
        onCreate(db)
    }

    fun checkUser(username: String, password: String): Boolean {
        val db = this.readableDatabase
        val query = "SELECT * FROM $TABLE_USER WHERE $COLUMN_USERNAME = ? AND $COLUMN_PASSWORD = ?"
        val cursor = db.rawQuery(query, arrayOf(username, password))
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }
}