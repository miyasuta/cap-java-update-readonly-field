using my.bookshop as my from '../db/data-model';

service CatalogService {
    entity Books as projection on my.Books actions {
        action updatePrivateField(newValue: String) returns Books
    };
}