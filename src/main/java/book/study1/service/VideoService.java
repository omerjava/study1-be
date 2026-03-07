package book.study1.service;

import book.study1.entity.Video;
import book.study1.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
public class VideoService {

    private final VideoRepository videoRepository;

    @Value("${video.upload-dir}")
    private String uploadDir;

    public VideoService(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    public Video uploadVideo(MultipartFile file) throws Exception {

        System.out.println("hello 2");

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Path filePath = uploadPath.resolve(fileName);

        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);


        String videoUrl = "http://localhost:8080/api/videos/stream/" + fileName;

        System.out.println("hello 3 fileName "+ fileName+" filepath: "+ filePath+ "video url: "+ videoUrl);


        Video video = Video.builder()
                .fileName(fileName)
                .filePath(filePath.toString())
                .videoUrl(videoUrl)
                .build();

        System.out.println("hello 4 video: "+ video);


        return videoRepository.save(video);
    }

    public List<Video> getVideos() {
        return videoRepository.findAll();
    }

    public Path getVideoPath(String fileName) {
        return Paths.get(uploadDir).resolve(fileName);
    }

    public void deleteVideo(Long id) throws Exception {

        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        Path path = Path.of(video.getFilePath());

        // delete file from disk
        if (Files.exists(path)) {
            Files.delete(path);
        }

        // delete database record
        videoRepository.deleteById(id);
    }

}
