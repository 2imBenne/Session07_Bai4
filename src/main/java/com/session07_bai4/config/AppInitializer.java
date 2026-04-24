package com.session07_bai4.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    private static final String UPLOAD_LOCATION = "C:/RikkeiFood_Temp/";
    private static final long MAX_FILE_SIZE = 2L * 1024L * 1024L;
    private static final long MAX_REQUEST_SIZE = 2L * 1024L * 1024L;

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return null;
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{AppConfiguration.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        MultipartConfigElement multipartConfig = new MultipartConfigElement(
                UPLOAD_LOCATION,
                MAX_FILE_SIZE,
                MAX_REQUEST_SIZE,
                0
        );
        registration.setMultipartConfig(multipartConfig);
    }
}
