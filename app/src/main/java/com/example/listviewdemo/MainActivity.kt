package com.example.listviewdemo

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        var items = listOf("Nguyen Van A", "Tran Van B")

        var lv = findViewById<ListView>(R.id.listView)
       // var adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1,items)
        var adapter = ItemAdapter(this,items)
        lv.adapter= adapter
    }
}
class ItemAdapter(context: Context,val items: List<String>): ArrayAdapter<String>(context,0,items)
{
    override fun getView(position: Int, view: View?, parent: ViewGroup): View{
        var item =items[position]
        var _view = view
        if(_view ==null)
            _view = LayoutInflater.from(context).inflate(R.layout.item_view,parent,false)
        var txtName = _view?.findViewById<TextView>(R.id.txtName)

        txtName?.text = item
        return _view
    }
}