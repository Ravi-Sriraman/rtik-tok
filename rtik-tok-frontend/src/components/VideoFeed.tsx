import React, { useState, useEffect, useCallback } from 'react';
import styled from 'styled-components';
import VideoPlayer from './VideoPlayer';
import VideoInfo from './VideoInfo';
import VideoActions from './VideoActions';
import { VideoMetadata, getAllVideos, getVideoStreamUrl } from '../services/api';

const FeedContainer = styled.div`
  height: 100vh;
  overflow-y: scroll;
  scroll-snap-type: y mandatory;
  -webkit-overflow-scrolling: touch;

  &::-webkit-scrollbar {
    display: none;
  }
  scrollbar-width: none;
`;

const VideoItem = styled.div`
  position: relative;
  height: 100vh;
  scroll-snap-align: start;
  background: black;
`;

const VideoFeed: React.FC = () => {
  const [videos, setVideos] = useState<VideoMetadata[]>([]);
  const [currentVideoIndex, setCurrentVideoIndex] = useState(0);
  const [loading, setLoading] = useState(true);

  const loadVideos = useCallback(async () => {
    try {
      const videoList = await getAllVideos();
      setVideos(videoList);
    } catch (error) {
      console.error('Failed to load videos:', error);
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    loadVideos();
  }, [loadVideos]);

  useEffect(() => {
    const handleScroll = () => {
      const scrollTop = document.documentElement.scrollTop || document.body.scrollTop;
      const windowHeight = window.innerHeight;
      const newIndex = Math.round(scrollTop / windowHeight);

      if (newIndex !== currentVideoIndex && newIndex < videos.length) {
        setCurrentVideoIndex(newIndex);
      }
    };

    window.addEventListener('scroll', handleScroll);
    return () => window.removeEventListener('scroll', handleScroll);
  }, [currentVideoIndex, videos.length]);

  const handleVideoEnd = useCallback(() => {
    if (currentVideoIndex < videos.length - 1) {
      window.scrollTo({
        top: (currentVideoIndex + 1) * window.innerHeight,
        behavior: 'smooth'
      });
    }
  }, [currentVideoIndex, videos.length]);

  const handleLike = (videoId: number) => {
    console.log('Liked video:', videoId);
  };

  const handleComment = (videoId: number) => {
    console.log('Comment on video:', videoId);
  };

  const handleShare = (videoId: number) => {
    console.log('Share video:', videoId);
  };

  if (loading) {
    return (
      <div style={{
        height: '100vh',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        background: 'black',
        color: 'white',
        fontSize: '18px'
      }}>
        Loading videos...
      </div>
    );
  }

  if (videos.length === 0) {
    return (
      <div style={{
        height: '100vh',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        background: 'black',
        color: 'white',
        fontSize: '18px',
        textAlign: 'center'
      }}>
        No videos available<br />
        Upload your first video to get started!
      </div>
    );
  }

  return (
    <FeedContainer>
      {videos.map((video, index) => (
        <VideoItem key={video.id}>
          <VideoPlayer
            src={getVideoStreamUrl(video.id)}
            isActive={index === currentVideoIndex}
            onVideoEnded={handleVideoEnd}
          />
          <VideoInfo
            title={video.title}
            description={video.description}
            uploadedAt={video.uploadedAt}
          />
          <VideoActions
            onLike={() => handleLike(video.id)}
            onComment={() => handleComment(video.id)}
            onShare={() => handleShare(video.id)}
          />
        </VideoItem>
      ))}
    </FeedContainer>
  );
};

export default VideoFeed;