package br.edu.ifpb.padroes.atv1.streamflix.decorators;
import br.edu.ifpb.padroes.atv1.streamflix.VideoComponent;

public class EncryptionDecorator extends VideoDecorator {
    public EncryptionDecorator(VideoComponent video) {
        super(video);
    }

    @Override
    public void play() {
        System.out.println(">>> Descriptografando vídeo para exibição segura...");
        super.play();
    }
}