package homework.dto;

public record ConversionResponse(
    String from,
    String to,
    double originalAmount,
    double convertedAmount,
    double exchangeRate
) {}