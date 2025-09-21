import React, { useState } from 'react';
import styled from 'styled-components';
import Header from './components/Header';
import VideoFeed from './components/VideoFeed';
import VideoUpload from './components/VideoUpload';

const AppContainer = styled.div`
  height: 100vh;
  overflow: hidden;
  background: black;
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'Roboto', 'Oxygen',
    'Ubuntu', 'Cantarell', 'Fira Sans', 'Droid Sans', 'Helvetica Neue',
    sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
`;

const MainContent = styled.main`
  padding-top: 60px;
  height: 100vh;
`;

function App() {
  const [showUpload, setShowUpload] = useState(false);

  const handleUploadClick = () => {
    setShowUpload(true);
  };

  const handleUploadClose = () => {
    setShowUpload(false);
  };

  const handleUploadSuccess = () => {
    setShowUpload(false);
    // Optionally refresh the video feed
    window.location.reload();
  };

  return (
    <AppContainer>
      <Header onUploadClick={handleUploadClick} />
      <MainContent>
        <VideoFeed />
      </MainContent>
      {showUpload && (
        <VideoUpload
          onClose={handleUploadClose}
          onUploadSuccess={handleUploadSuccess}
        />
      )}
    </AppContainer>
  );
}

export default App;
