import { useEffect, useState } from "react";

const PASSWORD_REGEX = /^[A-Za-z0-9@$!%*?&#_-]+$/;

const ProfileForm = () => {
    const [userData, setUserData] = useState({
        username: "",
        email: "",
        password: "",
    });
    const [error, setError] = useState(null);
    const [success, setSuccess] = useState(false);

    const fetchProfileData = async () => {
        const url = import.meta.env.VITE_API_URL + "/user";
        fetch(url, {
            method: "GET",
            credentials: "include",
            headers: {
                "Content-Type": "application/json",
            },
        })
            .then((response) => response.json())
            .then((data) => {
                console.log(data);
                setUserData({
                    username: data.username,
                    email: data.email,
                    password: "",
                });
            })
            .catch((error) => {
                console.error("Error:", error);
            });
    };

    const validatePassword = (value) => {
        if (/\s/.test(value)) {
            return "Le mot de passe ne doit pas contenir d'espace.";
        }
        if (!PASSWORD_REGEX.test(value)) {
            return "Caractères autorisés : lettres, chiffres, et @$!%*?&#_-";
        }
        if (value.length < 8) {
            return "Le mot de passe doit contenir au moins 8 caractères.";
        }
        return "";
    };

    const handleSubmit = async (e) => {
        e.preventDefault();
        const url = import.meta.env.VITE_API_URL + "/user";
        if (
            userData.password != null &&
            !validatePassword.test(userData.password)
        ) {
            return validatePassword.test(userData.password);
        }
        fetch(url, {
            method: "PUT",
            credentials: "include",
            headers: {
                "Content-Type": "application/json",
            },
            body: JSON.stringify(userData),
        }).then(async (response) => {
            const res = await response.json();

            if (response.ok) {
                setSuccess(res.message);
                setError(null);
            } else {
                setError(res.message);
                setSuccess(false);
            }
        });
    };

    useEffect(() => {
        fetchProfileData();
    }, []);

    return (
        <form className="profile-form" onSubmit={handleSubmit}>
            <div className="inputs">
                <div className="form-group">
                    <label htmlFor="username">Username</label>
                    <input
                        type="text"
                        id="username"
                        name="username"
                        value={userData.username || ""}
                        onChange={(e) =>
                            setUserData({
                                ...userData,
                                username: e.target.value,
                            })
                        }
                    />
                </div>
                <div className="form-group">
                    <label htmlFor="email">Mail</label>
                    <input
                        type="email"
                        id="email"
                        name="email"
                        value={userData.email || ""}
                        onChange={(e) =>
                            setUserData({ ...userData, email: e.target.value })
                        }
                    />
                </div>
                <div className="form-group">
                    <label htmlFor="password">Mot de passe</label>
                    <input
                        type="password"
                        id="password"
                        name="password"
                        placeholder="********"
                        onChange={(e) =>
                            setUserData({
                                ...userData,
                                password: e.target.value,
                            })
                        }
                    />
                </div>
                {success && (
                    <p className="form-message form-message--success">
                        {success}
                    </p>
                )}
                {error && (
                    <p className="form-message form-message--error">{error}</p>
                )}
            </div>
            <button type="submit" className="btn--primary">
                Modifier
            </button>

            {success && <p>{success}</p>}
            {error && <p>{error}</p>}
        </form>
    );
};

export default ProfileForm;
