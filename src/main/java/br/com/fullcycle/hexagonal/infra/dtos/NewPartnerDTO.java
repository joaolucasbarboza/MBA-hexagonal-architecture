package br.com.fullcycle.hexagonal.infra.dtos;

public record NewPartnerDTO(
         String name,
         String document,
         String email
) {
}
