import axios from 'axios';

const API_BASE_URL = 'http://192.168.0.244:8080/api/v1';

export interface VideoMetadata {
  id: number;
  title: string;
  description: string;
  url: string;
  fileName: string;
  contentType: string;
  fileSize: number;
  uploadedBy: number;
  uploadedAt: number;
}

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const getAllVideos = async (): Promise<VideoMetadata[]> => {
  const response = await api.get('/videos/all');
  return response.data;
};

export const getVideoMetadata = async (videoId: number): Promise<VideoMetadata> => {
  const response = await api.get(`/videos/${videoId}/metadata`);
  return response.data;
};

export const uploadVideo = async (file: File, title: string, description: string): Promise<VideoMetadata> => {
  const formData = new FormData();
  formData.append('file', file);
  formData.append('title', title);
  formData.append('description', description);

  const response = await api.post('/videos/upload', formData, {
    headers: {
      'Content-Type': 'multipart/form-data',
    },
  });

  return response.data;
};

export const getVideoStreamUrl = (videoId: number): string => {
  return `${API_BASE_URL}/videos/stream/${videoId}`;
};

export default api;