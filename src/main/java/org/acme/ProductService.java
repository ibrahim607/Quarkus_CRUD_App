package org.acme;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;

@Path("/products")
public class ProductService {
    public static List<Product> products = new ArrayList<>();
    private static int idCounter = 1;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getProducts() {
        return Response.ok(products).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addProduct(Product product) {
        product.setProductId(idCounter++);
        products.add(product);
        return Response.status(Response.Status.CREATED).entity(product).build();
    }

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response removeProduct(@PathParam("id") int id) {
        Product p = products.stream()
                .filter(product1 -> product1.getProductId() == id)
                .findFirst()
                .orElse(null);
        if (p == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        products.remove(p);
        return Response.ok().build();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateProduct(@PathParam("id") int id, Product product) {
        Product p = products.stream()
                .filter(prod -> prod.getProductId() == id)
                .findFirst()
                .orElse(null);
        if (p == null) {
            throw new WebApplicationException(Response.Status.NOT_FOUND);
        }
        p.setProductName(product.getProductName());
        p.setProductPrice(product.getProductPrice());
        p.setProductQuantity(product.getProductQuantity());
        return Response.ok(p).build();
    }
}
