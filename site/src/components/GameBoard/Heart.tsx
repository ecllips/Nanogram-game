import React from 'react';
import styled from 'styled-components';

const HeartIcon = styled.span`
  font-size: 24px;
  color: #e84393;
  margin-right: 5px;
`;

const Heart: React.FC = () => {
    return <HeartIcon>&#x2665;</HeartIcon>;
};

export default Heart;
