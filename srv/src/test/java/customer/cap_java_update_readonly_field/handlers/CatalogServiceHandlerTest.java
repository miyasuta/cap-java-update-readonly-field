package customer.cap_java_update_readonly_field.handlers;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;

import org.junit.jupiter.api.Test;

import com.sap.cds.reflect.CdsModel;
import com.sap.cds.services.persistence.PersistenceService;

import cds.gen.catalogservice.CatalogService;

class CatalogServiceHandlerTest {

	@Test
	void testHandlerCreation() {
		PersistenceService db = mock(PersistenceService.class);
		CatalogService service = mock(CatalogService.class);
		CdsModel model = mock(CdsModel.class);

		CatalogServiceHandler handler = new CatalogServiceHandler(db, service, model);
		assertNotNull(handler);
	}

}
