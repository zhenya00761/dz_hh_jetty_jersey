package homework.dao;

import homework.dto.CurrencyRate;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

public class CurrencyDao {

  private final static HashMap<String, CurrencyRate> db = new HashMap<>();

  public CurrencyDao(){
    db.put("RUB", new CurrencyRate("RUB", "Российский рубль", 1.0));
    db.put("USD", new CurrencyRate("USD", "Доллар США", 95.5));
    db.put("EUR", new CurrencyRate("EUR", "Евро", 104.3));
    db.put("GBP", new CurrencyRate("GBP", "Фунт стерлингов", 122.8));
    db.put("CNY", new CurrencyRate("CNY", "Китайский юань", 13.2));
  }

  public Collection<CurrencyRate> getAllRates() {
    return new ArrayList<>(db.values());
  }

  public CurrencyRate getRateByCode(String code) {
    return db.get(code.toUpperCase());
  }

  public double convert(String fromCode, String toCode, double amount){
    CurrencyRate from = getRateByCode(fromCode);
    CurrencyRate to = getRateByCode(toCode);

    if (from == null || to == null) {
      return -1;
    }

    double amountInRub = amount * from.rateToRUB();
    return amountInRub / to.rateToRUB();
  }

  public double getTradeRate(String fromCode, String toCode) {
    CurrencyRate from = getRateByCode(fromCode);
    CurrencyRate to = getRateByCode(toCode);
    if (from == null || to == null) {
      return -1;
    }

    return from.rateToRUB() / to.rateToRUB();
  }
}
