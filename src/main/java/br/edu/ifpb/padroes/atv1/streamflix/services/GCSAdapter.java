package br.edu.ifpb.padroes.atv1.streamflix.services;

public class GCSAdapter implements VideoStorage {
    private GoogleCloudStorage gcsService = new GoogleCloudStorage();

    @Override
    public byte[] download(String id) {
        return gcsService.retrieveFile("my-project", id);
    }
}