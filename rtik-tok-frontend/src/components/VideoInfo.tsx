import React from 'react';
import styled from 'styled-components';

interface VideoInfoProps {
  title: string;
  description: string;
  uploadedAt: number;
}

const InfoContainer = styled.div`
  position: absolute;
  bottom: 100px;
  left: 20px;
  right: 80px;
  color: white;
  z-index: 10;
`;

const Title = styled.h2`
  font-size: 18px;
  font-weight: bold;
  margin: 0 0 8px 0;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.8);
`;

const Description = styled.p`
  font-size: 14px;
  margin: 0 0 8px 0;
  line-height: 1.4;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.8);
`;

const TimeStamp = styled.span`
  font-size: 12px;
  opacity: 0.8;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.8);
`;

const VideoInfo: React.FC<VideoInfoProps> = ({ title, description, uploadedAt }) => {
  const formatDate = (timestamp: number) => {
    const date = new Date(timestamp);
    return date.toLocaleDateString();
  };

  return (
    <InfoContainer>
      <Title>{title}</Title>
      <Description>{description}</Description>
      <TimeStamp>{formatDate(uploadedAt)}</TimeStamp>
    </InfoContainer>
  );
};

export default VideoInfo;