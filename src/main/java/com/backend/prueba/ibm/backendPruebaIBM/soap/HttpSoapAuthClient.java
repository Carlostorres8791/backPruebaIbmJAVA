package com.backend.prueba.ibm.backendPruebaIBM.soap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilderFactory;
import java.nio.charset.StandardCharsets;

/**
 * Implementación de SoapAuthClient que realiza la autenticación
 * mediante un servicio SOAP real usando HTTP.
 */
@Component
public class HttpSoapAuthClient implements  SoapAuthClient{

    private static final Logger log = LoggerFactory.getLogger(HttpSoapAuthClient.class);

    // URL del servicio SOAP, inyectable mediante config
    private String soapUrl = "http://webhost:8085/back/auth";

    public void setSoapUrl(String soapUrl) { this.soapUrl = soapUrl; }

    /**
     * Autentica un usuario enviando un request SOAP al endpoint configurado.
     * @param user Usuario
     * @param password Contraseña
     * @return SoapAuthResponse con los datos del usuario y resultado
     * @throws Exception si ocurre un error en la comunicación o parsing del XML
     */
    @Override
    public SoapAuthResponse authenticate(String user, String password) throws Exception {
        log.info("[HTTP SOAP] POST {}", soapUrl);

        String envelope = buildEnvelope(user, password);
        RestTemplate rest = new RestTemplate();

        // Encabezados para SOAP 1.2
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("application/soap+xml; charset=utf-8"));
        HttpEntity<String> requestEntity = new HttpEntity<>(envelope, headers);

        // Enviar request POST al servicio SOAP
        ResponseEntity<String> response = rest.exchange(
                soapUrl, HttpMethod.POST, requestEntity, String.class
        );

        String xml = response.getBody();
        if (xml == null) {
            throw new RuntimeException("Respuesta vacía del SOAP");
        }

        return parseSoapResponse(xml);
    }

    /**
     * Construye el envelope SOAP 1.2 con los datos del usuario.
     */
    private String buildEnvelope(String user, String password) {
        // SOAP 1.2, document/literal/wrapped según tu WSDL (operation: backend)
        return """
                <soap12:Envelope xmlns:soap12="http://www.w3.org/2003/05/soap-envelope" xmlns:tns="http://example.com/sample">
                  <soap12:Body>
                    <tns:backend>
                      <user>%s</user>
                      <password>%s</password>
                    </tns:backend>
                  </soap12:Body>
                </soap12:Envelope>
                """.formatted(escape(user), escape(password));
    }

    /**
     * Escapa caracteres especiales en XML.
     */
    private String escape(String s) {
        return s == null ? "" : s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
    }

    /**
     * Parse del XML SOAP y mapeo a SoapAuthResponse.
     */
    private SoapAuthResponse parseSoapResponse(String xml) throws Exception {
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder()
                .parse(new java.io.ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
        doc.getDocumentElement().normalize();

        // Busca elementos según el WSDL: backendResponse/resultCode, firstName, etc.
        int resultCode = getInt(doc, "resultCode");
        String firstName = getText(doc, "firstName");
        String lastName  = getText(doc, "lastName");
        int age          = getInt(doc, "age");
        String photoB64  = getText(doc, "profilePhoto");
        String videoId   = getText(doc, "video");

        return new SoapAuthResponse(resultCode, firstName, lastName, age, photoB64, videoId);
    }

    /**
     * Obtiene el texto del primer nodo encontrado con el tag dado.
     */
    private String getText(Document doc, String tag) {
        NodeList list = doc.getElementsByTagName(tag);
        if (list.getLength() == 0) return null;
        Node n = list.item(0);
        return n.getTextContent();
    }

    /**
     * Convierte a entero el valor del nodo, devuelve 0 si falla.
     */
    private int getInt(Document doc, String tag) {
        String t = getText(doc, tag);
        try { return Integer.parseInt(t); } catch (Exception e) { return 0; }
    }
}
