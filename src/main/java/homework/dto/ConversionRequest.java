package homework.dto;

public record ConversionRequest (
    String from,
    String to,
    double amount
)
{}
