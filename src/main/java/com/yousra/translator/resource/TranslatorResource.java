package com.yousra.translator.resource;

import com.yousra.translator.model.TranslationRequest;
import com.yousra.translator.model.TranslationResponse;
import com.yousra.translator.service.TranslationService;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/translate")
public class TranslatorResource {

    private final TranslationService service = new TranslationService();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response translate(TranslationRequest request) {
        if (request == null || request.getText() == null || request.getText().trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Text required")
                    .build();
        }

        TranslationResponse response = service.translate(request.getText());
        return Response.ok(response).build();
    }
}