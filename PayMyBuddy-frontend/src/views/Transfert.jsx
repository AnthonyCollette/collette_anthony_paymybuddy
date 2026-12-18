import { useState } from "react";
import Nav from "../components/Nav";
import { useAuth } from "../context/AuthContext";

const Transfert = () => {
    const { user, refreshUser } = useAuth();
    const [amountToDeposit, setAmountToDeposit] = useState(0);
    const [amountToDepositError, setAmountToDepositError] = useState(null);
    const [amountToTransfer, setAmountToTransfer] = useState(0);
    const [amountToTransferError, setAmountToTransferError] = useState(null);
    const [description, setDescription] = useState(null);
    const [connectionEmail, setConnectionEmail] = useState(null);

    const handleDeposit = (e) => {
        e.preventDefault();
        setAmountToDepositError(null);
        const validAmount = parseFloat(amountToDeposit);
        if (isNaN(validAmount) || validAmount <= 0) {
            setAmountToDepositError("Veuillez entrer un montant valide.");
            return;
        }

        fetch(import.meta.env.VITE_API_URL + "/balance/deposit", {
            method: "POST",
            credentials: "include",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({ amount: validAmount }),
        }).then(() => refreshUser());
    };

    const handleTransfer = (e) => {
        e.preventDefault();
        setAmountToTransferError(null);
        const validAmount = parseFloat(amountToTransfer);
        if (isNaN(validAmount) || validAmount <= 0) {
            setAmountToTransferError("Veuillez entrer un montant valide.");
            return;
        }

        fetch(import.meta.env.VITE_API_URL + "/balance/transfer", {
            method: "POST",
            credentials: "include",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify({
                receiverEmail: connectionEmail,
                amount: validAmount,
                description: description,
            }),
        }).then(() => refreshUser());
    };

    return (
        <div>
            <Nav />
            <main>
                <section className="section-pay container">
                    <div className="section-pay__balance">
                        <p>Solde : {user.balance.toFixed(2)}€</p>
                        <form
                            onSubmit={handleDeposit}
                            className="add-funds-form"
                        >
                            <input
                                type="number"
                                placeholder="Montant"
                                name="amount"
                                id="amount"
                                onChange={(e) =>
                                    setAmountToDeposit(
                                        parseFloat(e.target.value) || 0,
                                    )
                                }
                            />{" "}
                            {amountToDepositError && (
                                <p className="form-message form-message--error">
                                    {amountToDepositError}
                                </p>
                            )}
                            <button type="submit" className="btn--secondary">
                                Ajouter
                            </button>
                        </form>
                    </div>

                    <form className="pay-form" onSubmit={handleTransfer}>
                        <select
                            name="connection"
                            id="connection"
                            placeholder="Sélectionner une relation"
                            onChange={(e) => setConnectionEmail(e.target.value)}
                        >
                            {user.connections.map((connection) => (
                                <option
                                    key={connection.id}
                                    value={connection.email}
                                >
                                    {connection.username} · {connection.email}
                                </option>
                            ))}
                        </select>
                        <input
                            type="text"
                            name="description"
                            id="description"
                            placeholder="Description"
                            onChange={(e) => setDescription(e.target.value)}
                        />
                        <input
                            type="number"
                            name="amount"
                            id="amount"
                            placeholder="0"
                            min="1"
                            max={user.balance.toFixed(2)}
                            onChange={(e) =>
                                setAmountToTransfer(e.target.value)
                            }
                        />
                        {amountToTransferError && (
                            <p className="form-message form-message--error">
                                {amountToTransferError}
                            </p>
                        )}
                        <button type="submit" className="btn--secondary">
                            Payer
                        </button>
                    </form>
                </section>
            </main>
        </div>
    );
};

export default Transfert;
