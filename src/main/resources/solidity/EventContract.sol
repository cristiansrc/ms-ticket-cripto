// SPDX-License-Identifier: MIT
pragma solidity ^0.8.20;

import "@openzeppelin/contracts/token/ERC721/extensions/ERC721URIStorage.sol";
import "@openzeppelin/contracts/access/Ownable.sol";

/**
 * @title EventContract
 * @dev Contrato para un evento, basado en el estándar ERC721 (NFT).
 * Cada NFT representa un ticket único para el evento.
 */
contract EventContract is ERC721URIStorage, Ownable {
    uint256 private _nextTokenId = 1;

    uint256 public immutable maxSupply;

    /**
     * @dev El constructor inicializa el contrato.
     * @param name_ El nombre de la colección de tickets (ej: "Concierto de Rock").
     * @param symbol_ El símbolo de la colección (ej: "CKR").
     * @param maxSupply_ El número máximo de tickets que se pueden crear.
     */
    constructor(string memory name_, string memory symbol_, uint256 maxSupply_)
        ERC721(name_, symbol_)
        Ownable()
    {
        maxSupply = maxSupply_;
    }

    /**
     * @dev Crea un nuevo ticket (NFT) y lo asigna a una dirección.
     * Solo el dueño del contrato puede llamar a esta función.
     */
    function safeMint(address to, string memory tokenMetadata) public onlyOwner {
        uint256 tokenId = _nextTokenId;
        require(tokenId <= maxSupply, "All tickets have been minted");

        _nextTokenId++;
        _safeMint(to, tokenId);
        _setTokenURI(tokenId, tokenMetadata);
    }
}