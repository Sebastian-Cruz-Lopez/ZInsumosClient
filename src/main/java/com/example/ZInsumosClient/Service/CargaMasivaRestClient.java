package com.example.ZInsumosClient.Service;

import com.example.ZInsumosClient.ML.ResultValidaDatos;
import com.example.ZInsumosClient.Util.MultipartInputStreamFileResource;
import java.io.IOException;
import java.util.List;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CargaMasivaRestClient {

    private final String SERVICE_URL = "http://localhost:8080/service/carga-masiva/upload";

    public List<ResultValidaDatos> procesarArchivoExcel(MultipartFile archivo) {

        try {
            RestTemplate restTemplate = new RestTemplate();

            // Encabezados
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            // Body con el archivo usando MultipartInputStreamFileResource
            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            Resource fileResource = new MultipartInputStreamFileResource(archivo.getInputStream(), archivo.getOriginalFilename());
            body.add("archivo", fileResource);

            // Request
            HttpEntity<MultiValueMap<String, Object>> requestEntity = new HttpEntity<>(body, headers);

            // Enviar POST al Service
            ResponseEntity<List<ResultValidaDatos>> response = restTemplate.exchange(
                    SERVICE_URL,
                    HttpMethod.POST,
                    requestEntity,
                    new ParameterizedTypeReference<List<ResultValidaDatos>>() {
            }
            );

            return response.getBody();

        } catch (IOException e) {
            throw new RuntimeException("Error al procesar el archivo: " + e.getMessage(), e);
        }
    }
}
