package com.example.ZInsumosClient.Controller;

import com.example.ZInsumosClient.ML.ResultValidaDatos;
import com.example.ZInsumosClient.Service.CargaMasivaRestClient;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/insumos")
public class InsumosControllerClient {

    @Autowired
    private CargaMasivaRestClient cargaMasivaRestService;

    @GetMapping
    public String mostrarFormulario() {
        return "Insumos";
    }

    @PostMapping("/upload")
    public String procesarArchivo(@RequestParam("archivo") MultipartFile archivo, Model model) {
        List<ResultValidaDatos> listaErrores = cargaMasivaRestService.procesarArchivoExcel(archivo);

        model.addAttribute("listaErrores", listaErrores);

        boolean hayErrores = listaErrores != null && !listaErrores.isEmpty();
        model.addAttribute("hayErrores", hayErrores);

        if (!hayErrores) {
            model.addAttribute("mensajeExito", "Archivo procesado correctamente.");
        }

        return "Insumos";
    }

}
