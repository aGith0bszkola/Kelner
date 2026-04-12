package com.example.kelner;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;

public class FoodSelector extends AppCompatActivity {

    // Statyczna baza danych - pamięta zamówienia stolików nawet po wyjściu z tej aktywności
    private static final HashMap<String, ArrayList<String>> allOrders = new HashMap<>();

    ListView listViewMenu, listViewOrder;
    ArrayList<String> tableOrder;
    ArrayAdapter<String> orderAdapter;
    String currentTable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_selector);


        currentTable = getIntent().getStringExtra("TABLE_NAME");
        setTitle("Zamówienie: " + currentTable);


        if (!allOrders.containsKey(currentTable)) {
            allOrders.put(currentTable, new ArrayList<>());
        }
        tableOrder = allOrders.get(currentTable);


        listViewMenu = findViewById(R.id.ListViewFood);
        listViewOrder = findViewById(R.id.ListViewOrder);

        String[] dishes = {
                "Spaghetti Carbonara", "Spaghetti Bolognese", "Penne all’Arrabbiata",
                "Tagliatelle al Tartufo", "Lasagne al Forno", "Ravioli Ricotta e Spinaci",
                "Gnocchi al Pesto", "Fettuccine Alfredo", "Risotto ai Funghi",
                "Risotto allo Zafferano", "Pizza Margherita", "Pizza Capricciosa",
                "Pizza Quattro Formaggi", "Pizza Diavola", "Pizza Prosciutto e Funghi",
                "Osso Buco alla Milanese", "Saltimbocca alla Romana", "Pollo al Marsala",
                "Pollo alla Cacciatora", "Branzino al Forno", "Calamari Fritti",
                "Gamberi alla Griglia", "Bistecca alla Fiorentina", "Bruschetta al Pomodoro",
                "Caprese", "Carpaccio di Manzo", "Vitello Tonnato", "Prosciutto e Melone",
                "Focaccia", "Antipasto Misto", "Minestrone", "Zuppa di Pomodoro",
                "Zuppa di Pesce", "Tiramisu", "Panna Cotta", "Cannoli Siciliani",
                "Gelato", "Semifreddo", "Zabaglione", "Espresso", "Cappuccino",
                "Latte Macchiato", "Caffè Americano", "Aperol Spritz", "Negroni",
                "Limoncello", "Prosecco", "Chianti", "San Pellegrino"
        };


        ArrayAdapter<String> menuAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dishes);
        listViewMenu.setAdapter(menuAdapter);

        orderAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, tableOrder);
        listViewOrder.setAdapter(orderAdapter);


        listViewMenu.setOnItemClickListener((parent, view, position, id) -> {
            String selectedDish = dishes[position];
            tableOrder.add(selectedDish);
            orderAdapter.notifyDataSetChanged();
        });


        listViewOrder.setOnItemClickListener((parent, view, position, id) -> {
            tableOrder.remove(position);
            orderAdapter.notifyDataSetChanged();
        });
    }
}