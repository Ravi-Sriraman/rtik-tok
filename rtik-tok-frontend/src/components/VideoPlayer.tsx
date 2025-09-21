import React, { useRef, useEffect, useState } from 'react';
import styled from 'styled-components';

interface VideoPlayerProps {
  src: string;
  isActive: boolean;
  onVideoEnded?: () => void;
}

const VideoContainer = styled.div<{ isActive: boolean }>`
  position: relative;
  width: 100%;
  height: 100vh;
  background: black;
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: ${props => props.isActive ? 1 : 0.7};
  transition: opacity 0.3s ease;
`;

const StyledVideo = styled.video`
  width: 100%;
  height: 100%;
  object-fit: cover;
  background: black;
`;

const PlayPauseButton = styled.button`
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  background: rgba(255, 255, 255, 0.8);
  border: none;
  border-radius: 50%;
  width: 60px;
  height: 60px;
  font-size: 24px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity 0.3s ease;

  ${VideoContainer}:hover & {
    opacity: 1;
  }
`;

const VideoPlayer: React.FC<VideoPlayerProps> = ({ src, isActive, onVideoEnded }) => {
  const videoRef = useRef<HTMLVideoElement>(null);
  const [isPlaying, setIsPlaying] = useState(false);

  useEffect(() => {
    if (videoRef.current) {
      if (isActive) {
        videoRef.current.play().then(() => {
          setIsPlaying(true);
        }).catch(console.error);
      } else {
        videoRef.current.pause();
        setIsPlaying(false);
      }
    }
  }, [isActive]);

  const handlePlayPause = () => {
    if (videoRef.current) {
      if (isPlaying) {
        videoRef.current.pause();
        setIsPlaying(false);
      } else {
        videoRef.current.play().then(() => {
          setIsPlaying(true);
        }).catch(console.error);
      }
    }
  };

  const handleVideoEnd = () => {
    setIsPlaying(false);
    if (onVideoEnded) {
      onVideoEnded();
    }
  };

  return (
    <VideoContainer isActive={isActive} onClick={handlePlayPause}>
      <StyledVideo
        ref={videoRef}
        src={src}
        loop
        muted
        playsInline
        onEnded={handleVideoEnd}
      />
      <PlayPauseButton>
        {isPlaying ? '⏸' : '▶'}
      </PlayPauseButton>
    </VideoContainer>
  );
};

export default VideoPlayer;