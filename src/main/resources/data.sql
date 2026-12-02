-- Jeu de données : agences
INSERT INTO agence (id_agence, nom, ville, adresse, telephone) VALUES
(1, 'AutoLoc Tunis Centre', 'Tunis', '12 Avenue Habib Bourguiba', '71000001'),
(2, 'AutoLoc Sousse', 'Sousse', '45 Boulevard du 14 Janvier', '73000002'),
(3, 'AutoLoc Sfax', 'Sfax', '8 Route de Tunis', '74000003');

-- Jeu de données : véhicules (chaque véhicule est rattaché à son agence via agence_id_agence)
INSERT INTO vehicule (id_vehicule, immatriculation, marque, modele, categorie, tarif_journalier, statut, agence_id_agence) VALUES
(1, '210 TU 1234', 'Renault', 'Clio', 'CITADINE', 80.00, 'DISPONIBLE', 1),
(2, '215 TU 5678', 'Peugeot', '508', 'BERLINE', 150.00, 'LOUE', 1),
(3, '220 TU 9012', 'Kia', 'Sportage', 'SUV', 200.00, 'DISPONIBLE', 1),
(4, '212 TU 3456', 'Volkswagen', 'Polo', 'CITADINE', 85.00, 'DISPONIBLE', 2),
(5, '218 TU 7890', 'Hyundai', 'Tucson', 'SUV', 190.00, 'MAINTENANCE', 2),
(6, '223 TU 2345', 'Fiat', 'Doblo', 'UTILITAIRE', 120.00, 'DISPONIBLE', 3),
(7, '225 TU 6789', 'Toyota', 'Corolla', 'BERLINE', 140.00, 'LOUE', 3);
