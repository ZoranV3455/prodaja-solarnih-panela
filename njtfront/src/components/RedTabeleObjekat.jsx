import React from 'react';
import { MdDelete, MdEdit } from 'react-icons/md';

// Komponenta za prikaz jednog reda u tabeli
const RedTabeleObjekat = ({ id, naziv, lokacija, onDelete, onUpdate }) => {
  return (
    <tr key={id}>
      <td>{id}</td>
      <td>{naziv}</td>
      <td>{lokacija}</td>
      <td>
        <button className="btn tiny danger" onClick={() => onDelete(id)}>
          <MdDelete />
        </button>
        <button className="btn tiny" onClick={() => onUpdate(id)}>
          <MdEdit />
        </button>
      </td>
    </tr>
  );
};

export default RedTabeleObjekat;
