package com.example.myapplication

import Data
import android.content.Context
import com.google.gson.GsonBuilder
import com.google.gson.JsonDeserializationContext
import com.google.gson.JsonDeserializer
import com.google.gson.JsonElement
import com.google.gson.reflect.TypeToken
import java.lang.reflect.Type
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter


class DataJson() {

    // класс для десериализации LocalDate
    class LocalDateDeserializer : JsonDeserializer<LocalDate> {
        override fun deserialize(
            json: JsonElement,
            typeOfT: Type,
            context: JsonDeserializationContext
        ): LocalDate {
            return LocalDate.parse(json.asString, DateTimeFormatter.ISO_LOCAL_DATE)
        }
    }

    // класс для десериализации LocalDateTime
    class LocalDateTimeDeserializer : JsonDeserializer<LocalDateTime> {
        override fun deserialize(
            json: JsonElement,
            typeOfT: Type,
            context: JsonDeserializationContext
        ): LocalDateTime {
            return LocalDateTime.parse(json.asString)
        }
    }

    fun loadAndParseJson(context: Context): List<Data> {
        // получение ресурса из raw
        val inputStream = context.resources.openRawResource(R.raw.data)
        val jsonString = inputStream.bufferedReader().use { it.readText() }

        // создание Gson и настройка десериализаторов
        val gsonBuilder = GsonBuilder()
        gsonBuilder.registerTypeAdapter(LocalDate::class.java, LocalDateDeserializer())
        gsonBuilder.registerTypeAdapter(LocalDateTime::class.java, LocalDateTimeDeserializer())
        val gson = gsonBuilder.create()

        // определение типа для списка
        val dataType = object : TypeToken<List<Data>>() {}.type

        return gson.fromJson(jsonString, dataType)
    }

}