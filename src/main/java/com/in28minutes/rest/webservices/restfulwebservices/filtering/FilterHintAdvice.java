package com.in28minutes.rest.webservices.restfulwebservices.filtering;

import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;
// ✅ Usa las clases de Jackson 3 (tools.jackson)
import tools.jackson.databind.ser.FilterProvider;
import tools.jackson.databind.ser.std.SimpleFilterProvider;
import tools.jackson.databind.ser.std.SimpleBeanPropertyFilter; // o la ruta correcta en tu versión


@ControllerAdvice(assignableTypes = {Filtering3Controller.class})
public class FilterHintAdvice implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        // ✅ Corregido: apunta a Filtering3Controller
        return returnType.getContainingClass().getSimpleName().equals("Filtering3Controller");
    }

    @Override
    public @Nullable Object beforeBodyWrite(@Nullable Object body, MethodParameter returnType,
            MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType,
            ServerHttpRequest request, ServerHttpResponse response) {
        return body;
    }

    @Override
    public Map<String, Object> determineWriteHints(Object body, MethodParameter returnType,
                                                    MediaType selectedContentType,
                                                    Class<? extends HttpMessageConverter<?>> selectedConverterType) {
        // ✅ Ahora usa las implementaciones de Jackson 3
        SimpleBeanPropertyFilter filter = SimpleBeanPropertyFilter.filterOutAllExcept("field1", "field3");
        FilterProvider filterProvider = new SimpleFilterProvider().addFilter("SomeFilterBean", filter);

        // La clave del hint para Jackson 3 es el nombre de la clase FilterProvider de tools.jackson
        return Map.of(tools.jackson.databind.ser.FilterProvider.class.getName(), filterProvider);
    }
}