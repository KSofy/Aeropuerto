package com.example.aeropuerto;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;

public class RegistroDBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "registros.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_NAME = "registros_biometricos";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NOMBRE = "nombre";
    public static final String COLUMN_NACIONALIDAD = "nacionalidad";
    public static final String COLUMN_HUELLA = "huella_data";
    public static final String COLUMN_IRIS = "iris_data";
    public static final String COLUMN_TIEMPO = "tiempo_proceso";
    public static final String COLUMN_FECHA = "fecha_registro";
    public static final String COLUMN_RESULTADO = "resultado";

    private static final String TABLE_CREATE =
            "CREATE TABLE " + TABLE_NAME + " (" +
            COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COLUMN_NOMBRE + " TEXT NOT NULL, " +
            COLUMN_NACIONALIDAD + " TEXT NOT NULL, " +
            COLUMN_HUELLA + " TEXT, " +
            COLUMN_IRIS + " TEXT, " +
            COLUMN_TIEMPO + " REAL, " +
            COLUMN_FECHA + " TEXT, " +
            COLUMN_RESULTADO + " TEXT);";

    public RegistroDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(TABLE_CREATE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public long insertarRegistro(String nombre, String nacionalidad, String huella, String iris, double tiempo, String fecha, String resultado) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOMBRE, nombre);
        values.put(COLUMN_NACIONALIDAD, nacionalidad);
        values.put(COLUMN_HUELLA, huella);
        values.put(COLUMN_IRIS, iris);
        values.put(COLUMN_TIEMPO, tiempo);
        values.put(COLUMN_FECHA, fecha);
        values.put(COLUMN_RESULTADO, resultado);
        long id = db.insert(TABLE_NAME, null, values);
        db.close();
        return id;
    }

    public ArrayList<RegistroBiometrico> obtenerTodosRegistros() {
        ArrayList<RegistroBiometrico> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_NAME, null, null, null, null, null, COLUMN_ID + " DESC");
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID));
                String nombre = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOMBRE));
                String nacionalidad = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NACIONALIDAD));
                String huella = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_HUELLA));
                String iris = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_IRIS));
                double tiempo = cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_TIEMPO));
                String fecha = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_FECHA));
                String resultado = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_RESULTADO));
                lista.add(new RegistroBiometrico(id, nombre, nacionalidad, huella, iris, tiempo, fecha, resultado));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return lista;
    }
}
