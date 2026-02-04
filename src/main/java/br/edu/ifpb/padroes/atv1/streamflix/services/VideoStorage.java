package br.edu.ifpb.padroes.atv1.streamflix.services;

public interface VideoStorage {
    byte[] download(String id);
}