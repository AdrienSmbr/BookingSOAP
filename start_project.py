#!/usr/bin/env python3
import subprocess
import os
import time
import json

project_paths = {
    'server': 'BookingSoap/BookingServer',
    'translator': 'BookingSoap/TranslationServer',
    'react': 'hotel-ui'
}

pid_file = 'project.pids'
pids = {}

def start_process(name, command, cwd_path):
    """Lance un processus en arrière-plan et sauvegarde son PID."""
    log_file = f'{name}.log'
    print(f"Lancement de : {name}...")
    print(f"  -> Commande : {' '.join(command)}")
    print(f"  -> Log dans : {log_file}")
    
    log = open(log_file, 'w')
    
    process = subprocess.Popen(
        command,
        stdout=log,
        stderr=log,
        cwd=cwd_path
    )
    
    pids[name] = process.pid

try:
    start_process(
        'server',
        ['mvn', 'spring-boot:run'],
        project_paths['server']
    )
    print("En attente du démarrage du serveur SOAP (15s)...")
    time.sleep(15) 
    
    start_process(
        'translator',
        ['mvn', 'spring-boot:run'],
        project_paths['translator']
    )
    print("En attente du démarrage du traducteur (10s)...")
    time.sleep(10)

    start_process(
        'react',
        ['npm', 'start'],
        project_paths['react']
    )
    print("En attente du démarrage de React (5s)...")
    time.sleep(5)

    with open(pid_file, 'w') as f:
        json.dump(pids, f)
    
    print("\n✅ Tous les services sont lancés !")
    print("Logs disponibles dans server.log, translator.log, et react.log")

except Exception as e:
    print(f"\n❌ ERREUR lors du lancement : {e}")
    print("Veuillez vérifier les chemins (project_paths) et les logs.")
