package DAO;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class Datoshelper extends SQLiteOpenHelper {
    public static final String NOMBREBD = "AgendaDB";
    public static final int VERSIONBD = 2; // Incrementa la versión

    public static class TABLA {
        public static final String NOMBRETABLA = "Datos";
        public static final String ID = "Id";
        public static final String NOMBRE = "nombre";
        public static final String EDAD = "edad";
        public static final String CORREO = "correo";
        public static final String TELEFONO = "telefono";
    }

    public static final String CONSULTA_CREAR_TABLA =
            "CREATE TABLE " + TABLA.NOMBRETABLA + " (" +
                    TABLA.ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    TABLA.NOMBRE + " TEXT NOT NULL, " +
                    TABLA.EDAD + " TEXT, " +
                    TABLA.CORREO + " TEXT, " +
                    TABLA.TELEFONO + " TEXT)";

    public static final String CONSULTA_ELIMINAR_TABLA =
            "DROP TABLE IF EXISTS " + TABLA.NOMBRETABLA;

    public Datoshelper(Context context) {
        super(context, NOMBREBD, null, VERSIONBD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CONSULTA_CREAR_TABLA);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Agregar columna teléfono si actualizas desde versión anterior
            db.execSQL("ALTER TABLE " + TABLA.NOMBRETABLA + " ADD COLUMN " + TABLA.TELEFONO + " TEXT");
        } else {
            db.execSQL(CONSULTA_ELIMINAR_TABLA);
            onCreate(db);
        }
    }
}