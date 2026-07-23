package com.picxin.testauth;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.toolbox.HttpHeaderParser;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Map;

public abstract class VolleyMultipartRequest extends Request<NetworkResponse> {

    private final String boundary = "apiclient-" + System.currentTimeMillis();
    private static final String LINE_FEED = "\r\n";

    private final Response.Listener<NetworkResponse> listener;

    public VolleyMultipartRequest(
            int method,
            String url,
            Response.Listener<NetworkResponse> listener,
            Response.ErrorListener errorListener
    ) {
        super(method, url, errorListener);
        this.listener = listener;
    }


    @Override
    public String getBodyContentType() {
        return "multipart/form-data;boundary=" + boundary;
    }

    @Override
    public byte[] getBody() throws AuthFailureError {

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        DataOutputStream dos = new DataOutputStream(bos);

        try {

            // Text Parameters
            Map<String, String> params = getParams();

            if (params != null && params.size() > 0) {
                for (Map.Entry<String, String> entry : params.entrySet()) {
                    buildTextPart(dos, entry.getKey(), entry.getValue());
                }
            }

            // File Parameters
            Map<String, DataPart> data = getByteData();

            if (data != null && data.size() > 0) {
                for (Map.Entry<String, DataPart> entry : data.entrySet()) {
                    buildDataPart(dos, entry.getValue(), entry.getKey());
                }
            }

            dos.writeBytes("--" + boundary + "--" + LINE_FEED);

            return bos.toByteArray();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    protected Response<NetworkResponse> parseNetworkResponse(NetworkResponse response) {
        return Response.success(response,
                HttpHeaderParser.parseCacheHeaders(response));
    }

    @Override
    protected void deliverResponse(NetworkResponse response) {
        listener.onResponse(response);
    }

    protected Map<String, String> getParams() throws AuthFailureError {
        return null;
    }

    protected Map<String, DataPart> getByteData() throws AuthFailureError {
        return null;
    }

    private void buildTextPart(DataOutputStream dataOutputStream,
                               String parameterName,
                               String parameterValue) throws IOException {

        dataOutputStream.writeBytes("--" + boundary + LINE_FEED);

        dataOutputStream.writeBytes(
                "Content-Disposition: form-data; name=\"" +
                        parameterName + "\"" + LINE_FEED);

        dataOutputStream.writeBytes(LINE_FEED);

        dataOutputStream.writeBytes(parameterValue);

        dataOutputStream.writeBytes(LINE_FEED);
    }

    private void buildDataPart(DataOutputStream dataOutputStream,
                               DataPart dataFile,
                               String inputName) throws IOException {

        dataOutputStream.writeBytes("--" + boundary + LINE_FEED);

        dataOutputStream.writeBytes(
                "Content-Disposition: form-data; name=\"" +
                        inputName +
                        "\"; filename=\"" +
                        dataFile.getFileName() +
                        "\"" +
                        LINE_FEED);

        if (dataFile.getType() != null && !dataFile.getType().trim().isEmpty()) {
            dataOutputStream.writeBytes(
                    "Content-Type: " +
                            dataFile.getType() +
                            LINE_FEED);
        }

        dataOutputStream.writeBytes(LINE_FEED);

        dataOutputStream.write(dataFile.getContent());

        dataOutputStream.writeBytes(LINE_FEED);
    }

    public static class DataPart {

        private final String fileName;
        private final byte[] content;
        private final String type;

        public DataPart(String fileName, byte[] content) {
            this(fileName, content, null);
        }

        public DataPart(String fileName, byte[] content, String type) {
            this.fileName = fileName;
            this.content = content;
            this.type = type;
        }

        public String getFileName() {
            return fileName;
        }

        public byte[] getContent() {
            return content;
        }

        public String getType() {
            return type;
        }
    }
}