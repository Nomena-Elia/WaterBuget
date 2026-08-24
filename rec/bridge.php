<?php
// 1. En-têtes CORS
header("Access-Control-Allow-Origin: *");
header("Access-Control-Allow-Methods: POST, OPTIONS");
header("Access-Control-Allow-Headers: Content-Type");
header("Content-Type: application/json; charset=UTF-8");

// 2. Gestion du preflight OPTIONS
if ($_SERVER['REQUEST_METHOD'] === 'OPTIONS') {
    http_response_code(200);
    exit();
}

if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    http_response_code(405);
    echo json_encode(["error" => "Méthode non autorisée. Utilisez POST."]);
    exit();
}

// 3. Lecture des données envoyées par le JS
$rawInput = file_get_contents('php://input');
$input = json_decode($rawInput, true);

if (!$input) {
    http_response_code(400);
    echo json_encode(["error" => "Payload JSON invalide."]);
    exit();
}

$capA   = (int)($input['capA'] ?? 0);
$capB   = (int)($input['capB'] ?? 0);
$target = (int)($input['target'] ?? 0);

// 4. Configuration Socket Java
$host = "127.0.0.1";
$port = 5000;
$timeout = 5; // secondes

// 5. Ouverture de la connexion avec le serveur Java
$socket = @fsockopen($host, $port, $errno, $errstr, $timeout);

if (!$socket) {
    http_response_code(503);
    echo json_encode([
        "error" => "Impossible de se connecter au serveur Java (port $port).",
        "details" => "$errstr ($errno)"
    ]);
    exit();
}

// 6. Envoi des paramètres au serveur Java (ex: "5,8,4\n")
$payload = "{$capA},{$capB},{$target}\n";
fwrite($socket, $payload);

// 7. Lecture de la réponse envoyée par Java
$sequence = [];
while (!feof($socket)) {
    $line = fgets($socket);
    if ($line === false) break;

    $line = trim($line);
    if ($line === "END" || empty($line)) {
        break;
    }

    // Extraction des états "a,b" envoyés par Java
    $parts = explode(",", $line);
    if (count($parts) === 2) {
        $sequence[] = [
            "a" => (int)$parts[0],
            "b" => (int)$parts[1]
        ];
    }
}

fclose($socket);

// 8. Envoi du tableau JSON final au navigateur
http_response_code(200);
echo json_encode($sequence);