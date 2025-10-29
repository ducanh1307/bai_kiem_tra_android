package com.example.contactmanager;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.contactmanager.adapters.ContactAdapter;
import com.example.contactmanager.models.Contact;
import com.example.contactmanager.storage.ContactStorage;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ContactAdapter adapter;
    private ContactStorage storage;
    private List<Contact> allContacts;
    private EditText etSearch;
    private static final int ADD_REQ = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        storage = new ContactStorage(this);
        allContacts = storage.getAllContacts();

        RecyclerView rv = findViewById(R.id.rvContacts);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ContactAdapter();
        rv.setAdapter(adapter);
        adapter.setList(allContacts);

        etSearch = findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            public void onTextChanged(CharSequence s, int st, int b, int c) { filter(s.toString()); }
            public void afterTextChanged(Editable s) {}
        });

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> {
            startActivityForResult(new Intent(this, AddContactActivity.class), ADD_REQ);
        });
    }

    private void filter(String text) {
        List<Contact> filtered = new ArrayList<>();
        for (Contact c : allContacts) {
            if (c.getName().toLowerCase().contains(text.toLowerCase())) {
                filtered.add(c);
            }
        }
        adapter.setList(filtered);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == ADD_REQ) {
            allContacts = storage.getAllContacts();
            filter(etSearch.getText().toString());
        }
    }
}
