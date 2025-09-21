import React from 'react';
import styled from 'styled-components';

interface VideoActionsProps {
  onLike?: () => void;
  onShare?: () => void;
  onComment?: () => void;
}

const ActionsContainer = styled.div`
  position: absolute;
  right: 20px;
  bottom: 100px;
  display: flex;
  flex-direction: column;
  gap: 20px;
  z-index: 10;
`;

const ActionButton = styled.button`
  background: rgba(255, 255, 255, 0.2);
  border: none;
  border-radius: 50%;
  width: 50px;
  height: 50px;
  color: white;
  font-size: 20px;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: background 0.3s ease;
  backdrop-filter: blur(10px);

  &:hover {
    background: rgba(255, 255, 255, 0.3);
  }

  &:active {
    transform: scale(0.95);
  }
`;

const VideoActions: React.FC<VideoActionsProps> = ({ onLike, onShare, onComment }) => {
  return (
    <ActionsContainer>
      <ActionButton onClick={onLike} title="Like">
        ❤️
      </ActionButton>
      <ActionButton onClick={onComment} title="Comment">
        💬
      </ActionButton>
      <ActionButton onClick={onShare} title="Share">
        📤
      </ActionButton>
    </ActionsContainer>
  );
};

export default VideoActions;