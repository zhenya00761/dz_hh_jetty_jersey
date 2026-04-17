package homework.resource;

import homework.dao.CurrencyDao;
import homework.dto.ConversionRequest;
import homework.dto.ConversionResponse;
import homework.dto.CurrencyRate;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Collection;

@Path("/currency")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CurrencyResource {

  private final CurrencyDao currencyDao = new CurrencyDao();

  @GET
  @Path("/rates")
  public Collection<CurrencyRate> getAllRates(){
    return currencyDao.getAllRates();
  }

  @GET
  @Path("/rates/{code}")
  public Response getRateByCode(@PathParam("code") String code) {
    CurrencyRate rate = currencyDao.getRateByCode(code);

    if (rate == null) {
      return Response.status(404).entity("Такой валюты нет: " + code).build();
    }

    return Response.ok(rate).build();
  }

  @POST
  @Path("/convert")
  public Response convert(ConversionRequest request) {

    if (request.from() == null || request.to() == null || request.amount() <= 0) {
      return Response.status(400).entity("Неверно введены данные").build();
    }

    double converted = currencyDao.convert(request.from(), request.to(), request.amount());
    double rate = currencyDao.getTradeRate(request.from(), request.to());

    if (converted == -1 || rate == -1) {
      return Response.status(404).entity("Валюты не найдены").build();
    }

    ConversionResponse response = new ConversionResponse(
        request.from().toUpperCase(),
        request.to().toUpperCase(),
        request.amount(),
        converted,
        rate
    );

    return Response.ok(response).build();
  }
}
