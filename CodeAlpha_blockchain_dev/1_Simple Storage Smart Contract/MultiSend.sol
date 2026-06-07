// SPDX-License-Identifier: MIT
pragma solidity ^0.8.0;

contract MultiSend {

    function sendEther(address[] calldata receivers) external payable {
        require(receivers.length > 0, "No receivers");
        require(msg.value > 0, "No Ether sent");

        uint amount = msg.value / receivers.length;
        require(amount > 0, "Insufficient Ether");

        for (uint i = 0; i < receivers.length; i++) {
            (bool success, ) = receivers[i].call{value: amount}("");
            require(success, "Ether transfer failed");
        }
    }
}
