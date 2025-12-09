package customer.cap_java_update_readonly_field.handlers;

import java.util.stream.Stream;

import javax.xml.catalog.Catalog;

import org.springframework.stereotype.Component;

import com.sap.cds.ql.Select;
import com.sap.cds.ql.Update;
import com.sap.cds.ql.cqn.CqnAnalyzer;
import com.sap.cds.ql.cqn.CqnUpdate;
import com.sap.cds.reflect.CdsModel;
import com.sap.cds.services.cds.CqnService;
import com.sap.cds.services.handler.EventHandler;
import com.sap.cds.services.handler.annotations.After;
import com.sap.cds.services.handler.annotations.On;
import com.sap.cds.services.handler.annotations.ServiceName;
import com.sap.cds.services.persistence.PersistenceService;

import cds.gen.catalogservice.CatalogService_;
import cds.gen.catalogservice.Books;
import cds.gen.catalogservice.BooksUpdatePrivateFieldContext;
import cds.gen.catalogservice.Books_;
import cds.gen.catalogservice.CatalogService;

@Component
@ServiceName(CatalogService_.CDS_NAME)
public class CatalogServiceHandler implements EventHandler {
	private final CqnAnalyzer analyzer;
	private final PersistenceService db;
	private final CatalogService service;

	CatalogServiceHandler(PersistenceService db, CatalogService service, CdsModel model) {
		this.analyzer = CqnAnalyzer.create(model);
		this.db = db;
		this.service = service;
	}

	@On(event = "updatePrivateField")
	public void updatePrivateField(BooksUpdatePrivateFieldContext context) {
		// Get Book ID
		Integer bookId = (Integer) analyzer.analyze(context.getCqn()).targetKeys().get(Books.ID);
		Books book = Books.create();
		book.setId(bookId);
		book.setPrivateField(context.getNewValue());
		book.setNonPrivateField(context.getEvent());

		// Update using persistence service
		CqnUpdate update = Update.entity(Books_.class).data(book);
		// db.run(update);
		service.run(update); // This does not update the read-only field

		// Get Updated Book
		Books updatedBook = db.run(Select.from(Books_.class).byId(bookId)).single(Books.class);
		context.setResult(updatedBook);
	}
	

}