package utils.url;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

public class URLBuilder {
    private String contextPath;
    private String path;
    private final Map<String, String> params;
    
    public URLBuilder() {
        this.params = new LinkedHashMap<>();
        this.contextPath = "";
    }
    
    public URLBuilder contextPath(String contextPath) {
        this.contextPath = contextPath != null ? contextPath : "";
        return this;
    }
    
    public URLBuilder path(String path) {
        this.path = path;
        return this;
    }
    
    public URLBuilder param(String name, String value) {
        if (value != null && !value.trim().isEmpty()) {
            params.put(name, value);
        }
        return this;
    }
    
    public URLBuilder param(String name, int value) {
        params.put(name, String.valueOf(value));
        return this;
    }
    
    public String build() {
        StringBuilder url = new StringBuilder();
        
        if (!contextPath.isEmpty())
            url.append(contextPath);
        
        if (path != null) {
            if (!path.startsWith("/"))
                url.append("/");
            url.append(path);
        }
        
        if (!params.isEmpty()) {
            url.append("?");
            boolean first = true;
            for (Map.Entry<String, String> entry : params.entrySet()) {
                if (!first)
                    url.append("&");
                url.append(encode(entry.getKey()))
                   .append("=")
                   .append(encode(entry.getValue()));
                first = false;
            }
        }
        
        return url.toString();
    }
    
    private String encode(String value) {
        try {
            return URLEncoder.encode(value, StandardCharsets.UTF_8.toString());
        } catch (UnsupportedEncodingException e) {
            return value;
        }
    }
}