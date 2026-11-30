package com.chubb.test.controller;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chubb.test.model.dtos.ClientDto;
import com.chubb.test.model.dtos.ServiceResponse;
import com.chubb.test.service.IClientService;

@RestController
@CrossOrigin(origins = {"http://localhost:8080"})
@RequestMapping("/api")
@Tag(name = "ClientController", description = "Controller para clientes")
public class ClientController {
    @Autowired
    private IClientService clientService;

    @Operation(
            summary = "Metodo encargado de listar los clientes",
            description = "Busca los clientes"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200", description = "Retorna un listado de clientes", content = @Content(
                    mediaType = "application/json", schema = @Schema(implementation = ClientDto.class)
            )
            )
    }
    )
    @CrossOrigin(origins = "http://localhost:4200")
    @GetMapping("/clients")
    public ResponseEntity<List<ClientDto>> getClients() {
        return ResponseEntity.ok(clientService.findAll());

    }

    @Operation(
            summary = "Metodo encargado de guardar un cliente",
            description = "Guarda un cliente, si lo guarda retorna success true de lo contrario vacio"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200", description = "Cliente guardado", content = @Content(
                    mediaType = "application/json", schema = @Schema(implementation = ServiceResponse.class)
            )
            )
    }
    )
    @CrossOrigin(origins = "http://localhost:4200")
    @PostMapping("/client")
    public ResponseEntity<ServiceResponse> saveClient(@RequestBody ClientDto client) {
        ServiceResponse serviceReponse = new ServiceResponse();
        int result = clientService.save(client);
        if (result == 1) {
            serviceReponse.setSuccess(true);
            serviceReponse.setMessage("Client saved with sucesss");
        }

        return new ResponseEntity<>(serviceReponse, HttpStatus.OK);

    }

    @Operation(
            summary = "Metodo encargado de eliminar un cliente dado un id",
            description = "Busca un cliente por id, si lo encuentra lo elimina y responde 204, si no lo encuentra responde 404"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "204", description = "Cliente encontrado y eliminado", content = @Content(
                    mediaType = "application/json", schema = @Schema(implementation = ServiceResponse.class)
            )
            ),
            @ApiResponse(
                    responseCode = "404", description = "Cliente no encontrado", content = @Content
            )
    }
    )
    @DeleteMapping("/clientes/{id}")
    public ResponseEntity<ServiceResponse> deleteClient(
            @Parameter(description = "Es el id del cliente que se desea elminar") @PathVariable("id") Long id) {
        int result = clientService.delete(id);
        ServiceResponse serviceResponse = new ServiceResponse();
        if (result == 1) {
            serviceResponse.setSuccess(true);
            serviceResponse.setMessage("Client deleted successful");
            return new ResponseEntity(serviceResponse, HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity(serviceResponse, HttpStatus.NOT_FOUND);
    }


}
