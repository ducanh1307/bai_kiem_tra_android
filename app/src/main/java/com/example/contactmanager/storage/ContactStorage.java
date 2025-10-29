package com.example.contactmanager.storage;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.contactmanager.models.Contact;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ContactStorage {
    private static final String PREFS_NAME = "contacts_prefs";
    private static final String KEY_CONTACTS = "contacts_json";
    private final SharedPreferences prefs;
    private final Gson gson = new Gson();

    public ContactStorage(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public List<Contact> getAllContacts() {
        String json = prefs.getString(KEY_CONTACTS, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<Contact>>() {}.getType();
        return gson.fromJson(json, type);
    }

    public void saveAllContacts(List<Contact> contacts) {
        prefs.edit().putString(KEY_CONTACTS, gson.toJson(contacts)).apply();
    }

    public void addContact(Contact contact) {
        List<Contact> list = getAllContacts();
        list.add(contact);
        saveAllContacts(list);
    }
}