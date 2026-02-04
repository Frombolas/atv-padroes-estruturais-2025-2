package br.edu.ifpb.padroes.atv1.streamflix.services;

public class S3Adapter implements VideoStorage {
    private AWSS3Service s3Service = new AWSS3Service();

    @Override
    public byte[] download(String id) {
        return s3Service.downloadFromS3("videos-bucket", id);
    }
}