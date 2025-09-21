import React from 'react';
import styled from 'styled-components';

interface HeaderProps {
  onUploadClick: () => void;
}

const HeaderContainer = styled.header`
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  height: 60px;
  background: rgba(0, 0, 0, 0.8);
  backdrop-filter: blur(10px);
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  z-index: 100;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
`;

const Logo = styled.h1`
  color: white;
  font-size: 24px;
  font-weight: bold;
  margin: 0;
  background: linear-gradient(45deg, #ff0050, #ff4081);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
`;

const Nav = styled.nav`
  display: flex;
  gap: 20px;
  align-items: center;
`;

const NavButton = styled.button`
  background: transparent;
  border: 2px solid rgba(255, 255, 255, 0.3);
  color: white;
  padding: 8px 16px;
  border-radius: 20px;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.3s ease;

  &:hover {
    background: rgba(255, 255, 255, 0.1);
    border-color: rgba(255, 255, 255, 0.5);
  }
`;

const UploadButton = styled(NavButton)`
  background: linear-gradient(45deg, #ff0050, #ff4081);
  border: none;
  font-weight: bold;

  &:hover {
    background: linear-gradient(45deg, #ff4081, #ff0050);
    transform: translateY(-1px);
  }
`;

const Header: React.FC<HeaderProps> = ({ onUploadClick }) => {
  return (
    <HeaderContainer>
      <Logo>RTikTok</Logo>
      <Nav>
        <NavButton>For You</NavButton>
        <NavButton>Following</NavButton>
        <UploadButton onClick={onUploadClick}>
          + Upload
        </UploadButton>
      </Nav>
    </HeaderContainer>
  );
};

export default Header;