## Purpose
Verify that fields with the @readonly annotation can only be updated using PersistenceService

## Related Code
```
entity Books {
  key ID : Integer;
  title  : localized String;
  stock  : Integer;
  privateField : String @readonly;
}
```

`handlers/CatalogServiceHandler.java`
```java
		CqnUpdate update = Update.entity(Books_.class).data(book);
		db.run(update);
		//service.run(update); // This does not update the read-only field
```