import React, { useState } from 'react';
import styled from 'styled-components';
import { uploadVideo } from '../services/api';

interface VideoUploadProps {
  onUploadSuccess?: () => void;
  onClose?: () => void;
}

const UploadContainer = styled.div`
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.9);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
`;

const UploadForm = styled.form`
  background: white;
  padding: 30px;
  border-radius: 12px;
  width: 90%;
  max-width: 500px;
  display: flex;
  flex-direction: column;
  gap: 20px;
`;

const Title = styled.h2`
  text-align: center;
  margin: 0;
  color: #333;
`;

const Input = styled.input`
  padding: 12px;
  border: 2px solid #ddd;
  border-radius: 8px;
  font-size: 16px;

  &:focus {
    outline: none;
    border-color: #007bff;
  }
`;

const TextArea = styled.textarea`
  padding: 12px;
  border: 2px solid #ddd;
  border-radius: 8px;
  font-size: 16px;
  resize: vertical;
  min-height: 100px;

  &:focus {
    outline: none;
    border-color: #007bff;
  }
`;

const FileInput = styled.input`
  padding: 12px;
  border: 2px dashed #ddd;
  border-radius: 8px;
  background: #f9f9f9;
  cursor: pointer;

  &:hover {
    border-color: #007bff;
  }
`;

const ButtonGroup = styled.div`
  display: flex;
  gap: 10px;
  justify-content: flex-end;
`;

const Button = styled.button<{ variant?: 'primary' | 'secondary' }>`
  padding: 12px 24px;
  border: none;
  border-radius: 8px;
  font-size: 16px;
  cursor: pointer;
  transition: background 0.3s ease;

  ${props => props.variant === 'primary' ? `
    background: #007bff;
    color: white;

    &:hover {
      background: #0056b3;
    }
  ` : `
    background: #6c757d;
    color: white;

    &:hover {
      background: #5a6268;
    }
  `}

  &:disabled {
    opacity: 0.6;
    cursor: not-allowed;
  }
`;

const LoadingSpinner = styled.div`
  border: 3px solid #f3f3f3;
  border-top: 3px solid #007bff;
  border-radius: 50%;
  width: 20px;
  height: 20px;
  animation: spin 1s linear infinite;
  margin-right: 10px;

  @keyframes spin {
    0% { transform: rotate(0deg); }
    100% { transform: rotate(360deg); }
  }
`;

const VideoUpload: React.FC<VideoUploadProps> = ({ onUploadSuccess, onClose }) => {
  const [title, setTitle] = useState('');
  const [description, setDescription] = useState('');
  const [file, setFile] = useState<File | null>(null);
  const [isUploading, setIsUploading] = useState(false);

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();

    if (!file || !title.trim()) {
      alert('Please select a video file and enter a title');
      return;
    }

    setIsUploading(true);

    try {
      await uploadVideo(file, title, description);
      alert('Video uploaded successfully!');
      setTitle('');
      setDescription('');
      setFile(null);
      if (onUploadSuccess) {
        onUploadSuccess();
      }
      if (onClose) {
        onClose();
      }
    } catch (error) {
      console.error('Upload failed:', error);
      alert('Upload failed. Please try again.');
    } finally {
      setIsUploading(false);
    }
  };

  const handleFileChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    const selectedFile = e.target.files?.[0];
    if (selectedFile && selectedFile.type.startsWith('video/')) {
      setFile(selectedFile);
    } else {
      alert('Please select a valid video file');
    }
  };

  return (
    <UploadContainer onClick={(e) => e.target === e.currentTarget && onClose?.()}>
      <UploadForm onSubmit={handleSubmit}>
        <Title>Upload New Video</Title>

        <Input
          type="text"
          placeholder="Video title"
          value={title}
          onChange={(e) => setTitle(e.target.value)}
          required
        />

        <TextArea
          placeholder="Video description"
          value={description}
          onChange={(e) => setDescription(e.target.value)}
        />

        <FileInput
          type="file"
          accept="video/*"
          onChange={handleFileChange}
          required
        />

        {file && (
          <p>Selected: {file.name} ({(file.size / 1024 / 1024).toFixed(2)} MB)</p>
        )}

        <ButtonGroup>
          <Button type="button" variant="secondary" onClick={onClose}>
            Cancel
          </Button>
          <Button type="submit" variant="primary" disabled={isUploading}>
            {isUploading && <LoadingSpinner />}
            {isUploading ? 'Uploading...' : 'Upload'}
          </Button>
        </ButtonGroup>
      </UploadForm>
    </UploadContainer>
  );
};

export default VideoUpload;