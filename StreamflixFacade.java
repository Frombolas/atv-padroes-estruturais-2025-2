package br.edu.ifpb.padroes.atv1.streamflix;

import br.edu.ifpb.padroes.atv1.streamflix.auth.AuthenticationService;
import br.edu.ifpb.padroes.atv1.streamflix.converter.VideoConverter;
import br.edu.ifpb.padroes.atv1.streamflix.services.VideoStorage;
import br.edu.ifpb.padroes.atv1.streamflix.stream.StreamingService;
import br.edu.ifpb.padroes.atv1.streamflix.subtitle.SubtitleService;

public class StreamflixFacade {
    public void watchVideo(String userId, String token, String videoId, VideoStorage storage) {
        AuthenticationService auth = new AuthenticationService();
        VideoConverter converter = new VideoConverter();
        SubtitleService subtitles = new SubtitleService();
        StreamingService streaming = new StreamingService();

        if (auth.authenticate(userId, token)) {
            byte[] rawVideo = storage.download(videoId); // Usa o ADAPTER aqui!
            byte[] convertedVideo = converter.convert(rawVideo, "MP4");
            subtitles.getSubtitles(videoId, "pt-BR");

            Video video = new Video(videoId, "Movie Title", convertedVideo);
            video.play();
            streaming.startStream(convertedVideo);
        }
    }
}