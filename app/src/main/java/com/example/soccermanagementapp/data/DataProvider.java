package com.example.soccermanagementapp.data;

import java.util.List;

public interface DataProvider<T> {
    List<T> getData();
}