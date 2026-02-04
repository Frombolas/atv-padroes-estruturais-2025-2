package br.edu.ifpb.padroes.atv1.streamflix.stream;

import java.util.HashMap;
import java.util.Map;

public class StreamingProxy extends StreamingService {

    private Map<String, byte[]> cache = new HashMap<>();

    public void startStream(String videoId, byte[] videoData) {
        if (cache.containsKey(videoId)) {
            System.out.println(">>> [PROXY] Vídeo encontrado no cache! Recuperando: " + videoId);
        } else {
            System.out.println(">>> [PROXY] Vídeo não está no cache. Buscando no serviço externo...");
            cache.put(videoId, videoData);
            super.startStream(videoData);
        }
    }
}