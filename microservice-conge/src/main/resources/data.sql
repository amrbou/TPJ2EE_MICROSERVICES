-- --- CONGÉS DE LAURENT (ID 1) ---
INSERT INTO demandes_conges (employe_id, date_debut, date_fin, motif, statut)
VALUES (1, '2024-08-01', '2024-08-15', 'Vacances été', 'APPROUVE');

INSERT INTO demandes_conges (employe_id, date_debut, date_fin, motif, statut)
VALUES (1, '2024-05-01', '2024-05-05', 'RTT', 'APPROUVE');

-- --- CONGÉS DE SOPHIE (ID 2) ---
INSERT INTO demandes_conges (employe_id, date_debut, date_fin, motif, statut)
VALUES (2, '2024-02-10', '2024-02-12', 'Maladie', 'EN_ATTENTE');

-- --- CONGÉS D'AGATHE (ID 3) ---
INSERT INTO demandes_conges (employe_id, date_debut, date_fin, motif, statut)
VALUES (3, '2024-12-24', '2024-12-26', 'Fêtes de famille', 'REJETE');

-- --- NOUVEAUX CONGÉS POUR LES AUTRES ---

-- ID 4 (Jean BON) : Congé paternité
INSERT INTO demandes_conges (employe_id, date_debut, date_fin, motif, statut)
VALUES (4, '2024-06-01', '2024-06-14', 'Paternité', 'APPROUVE');

-- ID 6 (Marie TIME) : Formation
INSERT INTO demandes_conges (employe_id, date_debut, date_fin, motif, statut)
VALUES (6, '2024-09-10', '2024-09-12', 'Formation Spring Boot', 'EN_ATTENTE');

-- ID 8 (Alain TERIEUR) : Déménagement
INSERT INTO demandes_conges (employe_id, date_debut, date_fin, motif, statut)
VALUES (8, '2024-03-20', '2024-03-21', 'Déménagement', 'APPROUVE');

-- ID 10 (Sarah CROCHE) : Sans solde
INSERT INTO demandes_conges (employe_id, date_debut, date_fin, motif, statut)
VALUES (10, '2024-11-01', '2024-11-30', 'Voyage Humanitaire', 'EN_ATTENTE');