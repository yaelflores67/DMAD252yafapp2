package DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;

import DTO.DatosDTO;

public class ConexionDAO {
    private SQLiteDatabase sqLiteDatabase;
    private Datoshelper datoshelper;
    private Context ctx;

    public ConexionDAO(Context ctx) {
        this.ctx = ctx;
        datoshelper = new Datoshelper(ctx);
    }

    public void open() {
        sqLiteDatabase = datoshelper.getWritableDatabase();
    }

    public void close() {
        if (sqLiteDatabase != null && sqLiteDatabase.isOpen()) {
            sqLiteDatabase.close();
        }
    }

    public List<DatosDTO> leerTodos() {
        List<DatosDTO> lista = new ArrayList<>();
        String[] columnas = {
                Datoshelper.TABLA.ID,
                Datoshelper.TABLA.NOMBRE,
                Datoshelper.TABLA.EDAD,
                Datoshelper.TABLA.CORREO,
                Datoshelper.TABLA.TELEFONO
        };

        Cursor cursor = null;
        try {
            cursor = sqLiteDatabase.query(
                    Datoshelper.TABLA.NOMBRETABLA,
                    columnas, null, null, null, null,
                    Datoshelper.TABLA.ID + " ASC"
            );

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    DatosDTO datosDTO = new DatosDTO();
                    datosDTO.setId(cursor.getInt(cursor.getColumnIndexOrThrow(Datoshelper.TABLA.ID)));
                    datosDTO.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(Datoshelper.TABLA.NOMBRE)));
                    datosDTO.setEdad(cursor.getString(cursor.getColumnIndexOrThrow(Datoshelper.TABLA.EDAD)));
                    datosDTO.setCorreo(cursor.getString(cursor.getColumnIndexOrThrow(Datoshelper.TABLA.CORREO)));
                    datosDTO.setTelefono(cursor.getString(cursor.getColumnIndexOrThrow(Datoshelper.TABLA.TELEFONO)));
                    lista.add(datosDTO);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Log.e("ConexionDAO", "Error al leer datos: " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return lista;
    }

    public long insertar(DatosDTO datosDTO) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(Datoshelper.TABLA.NOMBRE, datosDTO.getNombre());
        contentValues.put(Datoshelper.TABLA.EDAD, datosDTO.getEdad());
        contentValues.put(Datoshelper.TABLA.CORREO, datosDTO.getCorreo());
        contentValues.put(Datoshelper.TABLA.TELEFONO, datosDTO.getTelefono());

        return sqLiteDatabase.insert(Datoshelper.TABLA.NOMBRETABLA, null, contentValues);
    }

    public int actualizar(DatosDTO datosDTO) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(Datoshelper.TABLA.NOMBRE, datosDTO.getNombre());
        contentValues.put(Datoshelper.TABLA.EDAD, datosDTO.getEdad());
        contentValues.put(Datoshelper.TABLA.CORREO, datosDTO.getCorreo());
        contentValues.put(Datoshelper.TABLA.TELEFONO, datosDTO.getTelefono());

        String whereClause = Datoshelper.TABLA.ID + " = ?";
        String[] whereArgs = {String.valueOf(datosDTO.getId())};

        return sqLiteDatabase.update(Datoshelper.TABLA.NOMBRETABLA, contentValues, whereClause, whereArgs);
    }

    public int eliminar(int id) {
        String whereClause = Datoshelper.TABLA.ID + " = ?";
        String[] whereArgs = {String.valueOf(id)};

        return sqLiteDatabase.delete(Datoshelper.TABLA.NOMBRETABLA, whereClause, whereArgs);
    }

    public DatosDTO buscarPorId(int id) {
        String[] columnas = {
                Datoshelper.TABLA.ID,
                Datoshelper.TABLA.NOMBRE,
                Datoshelper.TABLA.EDAD,
                Datoshelper.TABLA.CORREO,
                Datoshelper.TABLA.TELEFONO
        };

        String selection = Datoshelper.TABLA.ID + " = ?";
        String[] selectionArgs = {String.valueOf(id)};

        Cursor cursor = null;
        try {
            cursor = sqLiteDatabase.query(
                    Datoshelper.TABLA.NOMBRETABLA,
                    columnas, selection, selectionArgs, null, null, null
            );

            if (cursor != null && cursor.moveToFirst()) {
                DatosDTO datosDTO = new DatosDTO();
                datosDTO.setId(cursor.getInt(cursor.getColumnIndexOrThrow(Datoshelper.TABLA.ID)));
                datosDTO.setNombre(cursor.getString(cursor.getColumnIndexOrThrow(Datoshelper.TABLA.NOMBRE)));
                datosDTO.setEdad(cursor.getString(cursor.getColumnIndexOrThrow(Datoshelper.TABLA.EDAD)));
                datosDTO.setCorreo(cursor.getString(cursor.getColumnIndexOrThrow(Datoshelper.TABLA.CORREO)));
                datosDTO.setTelefono(cursor.getString(cursor.getColumnIndexOrThrow(Datoshelper.TABLA.TELEFONO)));
                return datosDTO;
            }
        } catch (Exception e) {
            Log.e("ConexionDAO", "Error al buscar por ID: " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return null;
    }
}