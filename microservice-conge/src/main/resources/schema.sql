CREATE TABLE IF NOT EXISTS demandes_conges (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    employe_id BIGINT,
    date_debut DATE,
    date_fin DATE,
    motif VARCHAR(200),
    statut VARCHAR(50)
);