package com.uenp.frota.dao;

import com.mongodb.MongoClientSettings;
import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;
import org.bson.Document;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class Dao<T> {
    private static final String URI = "mongodb://localhost:27017";
    private static final String DATABASE = "frota_uenp";
    
    private final MongoClient mongoClient;
    private final MongoDatabase database;
    private final String collectionName;
    private final MongoCollection<T> collection;
    private final Class<T> entityClass;

    public Dao(Class<T> entityClass) {
        this.entityClass = entityClass;
        this.collectionName = entityClass.getSimpleName().toLowerCase() + "s";
        
        CodecRegistry pojoCodecRegistry = CodecRegistries.fromRegistries(
            MongoClientSettings.getDefaultCodecRegistry(),
            CodecRegistries.fromProviders(PojoCodecProvider.builder().automatic(true).build())
        );
        
        this.mongoClient = MongoClients.create(URI);
        this.database = mongoClient.getDatabase(DATABASE).withCodecRegistry(pojoCodecRegistry);
        this.collection = database.getCollection(collectionName, entityClass);
        
        criarIndices();
    }

    private void criarIndices() {
        // Índices serão criados conforme necessário
    }

    // CRUD Operations
    public void inserir(T objeto) {
        collection.insertOne(objeto);
    }

    public void atualizar(String campo, Object valor, T objeto) {
        collection.replaceOne(Filters.eq(campo, valor), objeto);
    }

    public boolean excluir(String campo, Object valor) {
        DeleteResult result = collection.deleteOne(Filters.eq(campo, valor));
        return result.getDeletedCount() > 0;
    }

    public T buscarPorId(String campo, Object valor) {
        return collection.find(Filters.eq(campo, valor)).first();
    }

    public T buscarPorId(ObjectId id) {
        return collection.find(Filters.eq("_id", id)).first();
    }

    public List<T> listarTodos() {
        List<T> lista = new ArrayList<>();
        collection.find().forEach(lista::add);
        return lista;
    }

    public List<T> listarAtivos() {
        List<T> lista = new ArrayList<>();
        collection.find(Filters.eq("ativo", true)).forEach(lista::add);
        return lista;
    }

    public List<T> filtrar(Bson filtro) {
        List<T> lista = new ArrayList<>();
        collection.find(filtro).forEach(lista::add);
        return lista;
    }

    public List<T> filtrarPorCampo(String campo, Object valor) {
        return filtrar(Filters.eq(campo, valor));
    }

    public List<T> filtrar(String campo1, Object valor1, String campo2, Object valor2) {
        Bson filtro = Filters.and(Filters.eq(campo1, valor1), Filters.eq(campo2, valor2));
        return filtrar(filtro);
    }

    public long contar() {
        return collection.countDocuments();
    }

    public long contarAtivos() {
        return collection.countDocuments(Filters.eq("ativo", true));
    }

    public void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}